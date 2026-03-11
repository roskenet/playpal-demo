"use client";

import Image from "next/image";
import { Button, Card, Flex, Space, Typography } from "antd";

const { Title, Paragraph } = Typography;

export default function Home() {
  return (
    <Flex
      justify="center"
      align="center"
      style={{ minHeight: "100vh", background: "#f5f5f5", padding: "2rem" }}
    >
      <Card style={{ maxWidth: 600, width: "100%" }}>
        <Flex vertical align="center" gap="large">
          <Image src="/next.svg" alt="Next.js logo" width={100} height={20} priority />
          <div>
            <Title level={2} style={{ textAlign: "center", marginBottom: 8 }}>
              Welcome to PlayPal
            </Title>
            <Paragraph type="secondary" style={{ textAlign: "center" }}>
              Built with Next.js · TypeScript · Tailwind · Ant Design
            </Paragraph>
          </div>
          <Space direction="horizontal" wrap>
            <Button type="primary" size="large" href="https://ant.design" target="_blank">
              Ant Design Docs
            </Button>
            <Button size="large" href="https://nextjs.org/docs" target="_blank">
              Next.js Docs
            </Button>
          </Space>
        </Flex>
      </Card>
    </Flex>
  );
}

